package org.example.evaluations.evaluation.controllers;

import java.util.UUID;

import org.example.evaluations.evaluation.dtos.CheckUpdateResponseDto;
import org.example.evaluations.evaluation.dtos.UpdateRequestDto;
import org.example.evaluations.evaluation.dtos.UpdateResponseDto;
import org.example.evaluations.evaluation.models.CheckUpdateStatus;
import org.example.evaluations.evaluation.models.UpdateStatus;
import org.example.evaluations.evaluation.models.Version;
import org.example.evaluations.evaluation.services.IDeployService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/update")
public class UpdateController {

    @Autowired
    private IDeployService deployService;

    //Implement your API here
    @PostMapping()
    public UpdateResponseDto postApi(@RequestBody UpdateRequestDto requestDto) {

        if (requestDto.getAppId() == null || requestDto.getVersion() == null) {
            throw new IllegalArgumentException("Either AppId or version is missing");
        }

        UpdateStatus status = deployService.update(requestDto.getAppId(), requestDto.getVersion());
        UpdateResponseDto responseDto = new UpdateResponseDto();
        responseDto.setAppId(requestDto.getAppId());
        responseDto.setVersion(new Version(requestDto.getVersion()));
        responseDto.setStatus(status);

        return responseDto;
    }

    @GetMapping("/{id}/installedVersion/{version}")
    public CheckUpdateResponseDto getApi(@PathVariable UUID id, @PathVariable String version) {
        if (id == null || version == null) {
            throw new IllegalArgumentException("Either AppId or version is missing");
        }
        Version ver = deployService.getLatestVersion(id, version);
        
        CheckUpdateResponseDto response = new CheckUpdateResponseDto();
        response.setAppId(id);
        response.setVersion(ver);
        if (ver == null) { 
            response.setStatus(CheckUpdateStatus.NO_UPDATE);
        } else {
            response.setStatus(CheckUpdateStatus.UPDATE_AVAILABLE);
        }

        return response;

    }
}
