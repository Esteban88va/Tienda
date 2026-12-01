package com.sena.tienda.servicesImplement;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.tienda.dto.AdministradorDto;
import com.sena.tienda.dto.AdministradorDtoResponse;
import com.sena.tienda.exceptions.RecursoDuplicadoException;
import com.sena.tienda.exceptions.RecursoNoEncontradoException;
import com.sena.tienda.mapper.AdministradorMapper;
import com.sena.tienda.models.auth.Rol;
import com.sena.tienda.models.auth.UsuarioAuth;
import com.sena.tienda.models.auth.UsuarioAuthRol;
import com.sena.tienda.models.usuario.Administrador;
import com.sena.tienda.models.usuario.Ciudad;
import com.sena.tienda.models.usuario.TipoDocumento;
import com.sena.tienda.repositoryes.AdministradorRepository;
import com.sena.tienda.repositoryes.CiudadRepository;
import com.sena.tienda.repositoryes.RolRepository;
import com.sena.tienda.repositoryes.TipoDocumentoRepository;
import com.sena.tienda.repositoryes.UsuarioAuthRepository;
import com.sena.tienda.repositoryes.UsuarioAuthRolRepository;
import com.sena.tienda.repositoryes.UsuarioRepository;
import com.sena.tienda.services.AdministradorService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor
public class AdministradorServicesImpl implements AdministradorService {
    private final UsuarioAuthRepository usuarioAuthRepository;
    private final AdministradorRepository administradorRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final AdministradorMapper administradorMapper;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioAuthRolRepository usuarioAuthRolRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final CiudadRepository ciudadRepository;




    @Override 
    @Transactional
    public AdministradorDtoResponse guardar(AdministradorDto administradorDto) {
      
        TipoDocumento tipoDocumento = tipoDocumentoRepository
        .findById(administradorDto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException(
                    "Tipo de documento no encontrado"));
        
               if (usuarioRepository.existsByTipoDocAndNumDoc(
                                tipoDocumento, administradorDto.getNumDoc())) {
                        throw new IllegalArgumentException("El documento ya se encuentra registrado");
                }

      Ciudad ciudad = ciudadRepository.findById(administradorDto.getCiudad())
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Ciudad no encontrada"));
    
        Administrador administrador = administradorMapper.toEntidad(administradorDto);

        administrador.setId(null);
        administrador.setTipoDoc(tipoDocumento);
        administrador.setCiudad(ciudad);
        
        Administrador administradorGuardado = administradorRepository.save(administrador);

        if (usuarioAuthRepository.existsByUser(administradorDto.getUser())) {
            throw new RecursoDuplicadoException(
                "El nombre de usuario ya está en uso");
        }

        UsuarioAuth auth = UsuarioAuth.builder()
                .usuario(administradorGuardado)
                .user(administradorDto.getUser())
                .pass(passwordEncoder.encode(administradorDto.getPassword()))
                .build();

    usuarioAuthRepository.save(auth);

    Rol rolAdministrador = rolRepository.findByNombre( "ROLE_ADMINISTRADOR")
            .orElseThrow(() -> new EntityNotFoundException(
                "Rol de administrador no encontrado"));

    UsuarioAuthRol asignacion = UsuarioAuthRol.builder()
            .usuarioAuth(auth)
            .rol(rolAdministrador)
            .activo(true)
            .fechaAsignacion(LocalDateTime.now())
            .observacion("Rol asignado automáticamente al registrar el administrador")
            .build();
    usuarioAuthRolRepository.save(asignacion);

    
        return administradorMapper.toDto(administradorGuardado);

    }
@Override
@Transactional(readOnly = true)
public AdministradorDtoResponse buscaAdminId(Long id) {
    Administrador administrador = administradorRepository.findById(id)
            .orElseThrow(() -> new RecursoNoEncontradoException(
                    "Administrador no encontrado con id: " + id));
    return administradorMapper.toDto(administrador);
}

@Override
@Transactional(readOnly = true)
public List<AdministradorDtoResponse> listarTodos() {
    return administradorRepository.findAll().stream()
            .map(administradorMapper::toDto)
            .toList();
}

@Override
@Transactional(readOnly = true)
public AdministradorDtoResponse buscarPorDocumento(Byte tipoDoc, String numDoc) {
    Administrador administrador = administradorRepository
            .findByTipoDocIdAndNumDoc(tipoDoc, numDoc)
            .orElseThrow(() -> new RecursoNoEncontradoException(
                    "Administrador no encontrado"));
    return administradorMapper.toDto(administrador);
}
    //Actualizar Administrador
    @Override
    @Transactional
    public AdministradorDtoResponse actualizar(Long id, AdministradorDto administradorDto) {
        Administrador administradorExistente = administradorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Administrador no encontrado con id: " + id));

    

        Ciudad ciudad = ciudadRepository.findById(administradorDto.getCiudad())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Ciudad no encontrada"));

        
        administradorExistente.setNom(administradorDto.getNomb());
        administradorExistente.setApe(administradorDto.getApell());
        administradorExistente.setDir(administradorDto.getDirec());
        administradorExistente.setTel(administradorDto.getTele());
        administradorExistente.setCiudad(ciudad);

        

        Administrador administradorActualizado = administradorRepository.save(administradorExistente);

        return administradorMapper.toDto(administradorActualizado);
    }

    //Eliminar Administrador
    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!administradorRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Administrador no encontrado con id: " + id);
        }
        administradorRepository.deleteById(id);
}
}