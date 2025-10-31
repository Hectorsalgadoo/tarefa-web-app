package br.com.fiap.resource;

import br.com.fiap.dto.TarefaDto;
import br.com.fiap.service.TarefaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/tarefas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class TarefaResource {

    @Inject
    TarefaService tarefaService;

    @GET
    public List<TarefaDto> listarTodas() {
        return tarefaService.listarTodas();
    }
}
