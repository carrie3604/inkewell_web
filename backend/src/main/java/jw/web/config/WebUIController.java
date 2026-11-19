package jw.web.config;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebUIController
{
    @GetMapping(value = {
            "{path:[^\\.]*}",
            "*/{path:[^\\.]*}",
            "*/*/{path:[^\\.]*}",
            "*/*/*/{path:[^\\.]*}"
    })
    public ResponseEntity<Resource> loadIndexHtml(@PathVariable final String path)
    {
        return ResponseEntity.ok(new ClassPathResource("/static/index.html"));
    }
}
