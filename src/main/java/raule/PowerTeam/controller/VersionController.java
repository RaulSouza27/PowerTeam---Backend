package raule.PowerTeam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import raule.PowerTeam.config.VersionConfig;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class VersionController {

    @Autowired
    private VersionConfig versionConfig;

    @GetMapping("/version")
    public ResponseEntity<?> getVersion() {
        return ResponseEntity.ok(Map.of(
                "name", versionConfig.getName(),
                "version", versionConfig.getVersion()
        ));
    }
}
