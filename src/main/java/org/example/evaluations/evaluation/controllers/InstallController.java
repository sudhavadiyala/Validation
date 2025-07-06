package org.example.evaluations.evaluation.controllers;

import org.example.evaluations.evaluation.dtos.InstallRequestDto;
import org.example.evaluations.evaluation.dtos.InstallResponseDto;
import org.example.evaluations.evaluation.models.InstallStatus;
import org.example.evaluations.evaluation.services.IDeployService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/install")
public class InstallController {

    @Autowired
    private IDeployService deployService;

    //Implement your API here
    @PostMapping()
    public InstallResponseDto postApi(@RequestBody InstallRequestDto requestDto) {
        if (requestDto.getAppId() == null) {
            throw new IllegalArgumentException("AppId is null");
        }

        InstallStatus status = deployService.install(requestDto.getAppId());
        InstallResponseDto dto = new InstallResponseDto();
        dto.setStatus(status);
        dto.setAppId(requestDto.getAppId());
        return dto;
    }
}
