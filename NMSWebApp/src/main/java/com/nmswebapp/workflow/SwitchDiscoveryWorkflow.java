package com.nmswebapp.workflow;

import com.nmswebapp.model.Switch;
import com.nmswebapp.repository.SwitchRepository;
import com.nmswebapp.snmp.SnmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SwitchDiscoveryWorkflow {
    @Autowired
    private SwitchRepository switchRepository;
    @Autowired
    private SnmpService snmpService;

    public Switch discoverAndAddSwitch(String ipAddress, String community, String role) {
        try {
            String sysName = snmpService.getSnmpData(ipAddress, community, "1.3.6.1.2.1.1.5.0"); // SNMP sysName OID
            Switch sw = new Switch();
            sw.setName(sysName);
            sw.setIpAddress(ipAddress);
            sw.setRole(role);
            return switchRepository.save(sw);
        } catch (Exception e) {
            // handle error, e.g. log or rethrow
            return null;
        }
    }
}
