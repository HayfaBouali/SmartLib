package tn.essat.smartlibserver.config;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.essat.smartlibserver.service.AdherentService;
import tn.essat.smartlibserver.service.EmpruntService;
import tn.essat.smartlibserver.service.LivreService;

@Configuration
public class McpConfig {

    @Bean
    public ToolCallbackProvider smartlibTools(LivreService livreService,
                                              AdherentService adherentService,
                                              EmpruntService empruntService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(livreService, adherentService, empruntService)
                .build();
    }
}