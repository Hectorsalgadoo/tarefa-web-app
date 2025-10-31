package br.com.fiap.dao;

import br.com.fiap.enums.StatusEnum;
import br.com.fiap.models.Tarefa;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped

public class TarefaDao {

    @Inject
    DataSource dataSource;

    public List<Tarefa> listar(){
        List<Tarefa> tarefas= new ArrayList<>();
        try(Connection connection= dataSource.getConnection();
            PreparedStatement ps = connection.prepareStatement("select * from tarefa");
            ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()){
                Tarefa tarefa = new Tarefa();
                tarefa.setId(rs.getLong("id"));
                tarefa.setDescricao(rs.getString("descricao"));
                tarefa.setDataLimite(rs.getDate("data_limite").toLocalDate());
                tarefa.setStatus(StatusEnum.valueOf(rs.getString("status")));
                tarefa.setResponsavel(rs.getString("responsavel"));
                tarefa.setTitulo(rs.getString("titulo"));
                tarefas.add(tarefa); }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return tarefas;
    }

}
