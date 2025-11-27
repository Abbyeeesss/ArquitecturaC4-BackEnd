
package com.tuempresa.consultas.cache;

import com.tuempresa.consultas.dto.LicenciaDTO;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class LicenciaCacheManager {

    private final Cache cache;

    public LicenciaCacheManager(CacheManager cacheManager) {
        this.cache = cacheManager.getCache("licencias");
    }

    public Optional<LicenciaDTO> getLicencia(String cedula) {
        if (cache == null) return Optional.empty();
        LicenciaDTO value = cache.get(cedula, LicenciaDTO.class);
        return Optional.ofNullable(value);
    }

    public void putLicencia(String cedula, LicenciaDTO licencia) {
        if (cache != null && licencia != null) {
            cache.put(cedula, licencia);
        }
    }
}
