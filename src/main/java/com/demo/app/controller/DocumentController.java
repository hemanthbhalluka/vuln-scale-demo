package com.demo.app.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import java.io.File;
@RestController @RequestMapping("/api/docs")
public class DocumentController {
    @GetMapping("/export")
    public Resource exportDoc(@RequestParam String filename) {
        return new FileSystemResource(new File("/opt/app/data/exports/" + filename));
    }
    @GetMapping("/view/{docId}")
    public String viewDoc(@PathVariable String docId) {
        return "Viewing doc: " + docId;
    }
}