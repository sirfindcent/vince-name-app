package com.vince.backend.controller;

import com.vince.backend.model.NameEntry;
import com.vince.backend.service.NameService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Takes incoming web requests for a specific name id and passes the request down to the service layer

@RestController
@RequestMapping("/api/names")
public class NameController {

    private final NameService service;

    public NameController(NameService service) {
        this.service = service;

    }

    @GetMapping("/{id}")
    public NameEntry getEntity(@PathVariable long id){
        return service.getNameById(id); // service layer
    }

    @GetMapping()
    public List<NameEntry> getAllNames(){
        return service.getAllNames();
    }
}

