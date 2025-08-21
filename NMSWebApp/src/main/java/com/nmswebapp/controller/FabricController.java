package com.nmswebapp.controller;

import com.nmswebapp.model.Fabric;
import com.nmswebapp.model.Switch;
import com.nmswebapp.repository.FabricRepository;
import com.nmswebapp.repository.SwitchRepository;
import com.nmswebapp.workflow.SwitchDiscoveryWorkflow;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fabrics")
public class FabricController {
    @Autowired
    private FabricRepository fabricRepository;
    @Autowired
    private SwitchRepository switchRepository;
    @Autowired
    private SwitchDiscoveryWorkflow switchDiscoveryWorkflow;

    @GetMapping
    public List<Fabric> getAllFabrics() {
        return fabricRepository.findAll();
    }

    @PostMapping
    public Fabric addFabric(@RequestBody Fabric fabric) {
        return fabricRepository.save(fabric);
    }

    @PostMapping("/{fabricId}/discover-switch")
    public Switch discoverAndAddSwitch(@PathVariable Long fabricId, @RequestParam String ipAddress, @RequestParam String community, @RequestParam String role) {
        Switch sw = switchDiscoveryWorkflow.discoverAndAddSwitch(ipAddress, community, role);
        if (sw != null) {
            Fabric fabric = fabricRepository.findById(fabricId).orElse(null);
            if (fabric != null) {
                List<Switch> switches = fabric.getSwitches();
                switches.add(sw);
                fabric.setSwitches(switches);
                fabricRepository.save(fabric);
            }
        }
        return sw;
    }
}
