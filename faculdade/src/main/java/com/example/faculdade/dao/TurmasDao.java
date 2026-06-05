package com.example.faculdade.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import org.springframework.stereotype.Repository;
import com.example.faculdade.entity.AlunoTurma;
import com.example.faculdade.entity.Turma;

@Repository
public class TurmasDao {

    public Connection Connection() {
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/faculdade",
                "postgres",
                "Vitor2601"
            );
            return conn;
        } catch (Exception e) {
            System.out.println("##### Erro de conexão #####");
            System.out.println(e.getMessage());
            return null;
        }
    }

    public Turma[] consultarTurmas() {
        Turma[] turmas = null;
        try {
            Connection conn = Connection();
            Statement query = conn.createStatement();

            ResultSet rsCount = query.executeQuery("SELECT COUNT(*) AS total FROM public.tb_turmas");
            int total = 0;
            if (rsCount.next()) {
                total = rsCount.getInt("total");
            }
            rsCount.close();

            turmas = new Turma[total];

            ResultSet rs = query.executeQuery("SELECT codigo, nome FROM public.tb_turmas");
            int i = 0;
            while (rs.next()) {
                int codigo = rs.getInt("codigo");
                String nome = rs.getString("nome");
                AlunoTurma[] alunos = consultarAlunosDaTurma(conn, codigo);
                turmas[i] = new Turma(codigo, nome, alunos);
                i++;
            }

            rs.close();
            query.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return turmas;
    }

    public Turma consultarTurmaPorCodigo(int codigo) {
        Turma turma = null;
        try {
            Connection conn = Connection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT codigo, nome FROM public.tb_turmas WHERE codigo = ?"
            );
            ps.setInt(1, codigo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String nome = rs.getString("nome");
                AlunoTurma[] alunos = consultarAlunosDaTurma(conn, codigo);
                turma = new Turma(codigo, nome, alunos);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return turma;
    }

    private AlunoTurma[] consultarAlunosDaTurma(Connection conn, int turmaCodigo) {
        AlunoTurma[] alunos = null;
        try {
            PreparedStatement psCount = conn.prepareStatement(
                "SELECT COUNT(*) AS total FROM public.tb_turma_alunos WHERE turma_codigo = ?"
            );
            psCount.setInt(1, turmaCodigo);
            ResultSet rsCount = psCount.executeQuery();
            int total = 0;
            if (rsCount.next()) {
                total = rsCount.getInt("total");
            }
            rsCount.close();
            psCount.close();

            alunos = new AlunoTurma[total];

            PreparedStatement ps = conn.prepareStatement(
                "SELECT a.matricula, a.nome, ta.nota1, ta.nota2, ta.nota3 " +
                "FROM public.tb_turma_alunos ta " +
                "JOIN public.tb_alunos a ON a.matricula = ta.aluno_matricula " +
                "WHERE ta.turma_codigo = ?"
            );
            ps.setInt(1, turmaCodigo);
            ResultSet rs = ps.executeQuery();

            int i = 0;
            while (rs.next()) {
                alunos[i] = new AlunoTurma(
                    rs.getInt("matricula"),
                    rs.getString("nome"),
                    rs.getDouble("nota1"),
                    rs.getDouble("nota2"),
                    rs.getDouble("nota3")
                );
                i++;
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return alunos;
    }

    public int adicionarTurma(String nome) {
        int linhas = -1;
        try {
            Connection conn = Connection();
            String sql = "INSERT INTO public.tb_turmas (nome) VALUES (?)";
            PreparedStatement insert = conn.prepareStatement(sql);
            insert.setString(1, nome);
            linhas = insert.executeUpdate();
            insert.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return linhas;
    }
    
    public int matricularAluno(int turmaCodigo, int alunoMatricula) {
        int linhas = -1;
        try {
            Connection conn = Connection();
            String sql = "INSERT INTO public.tb_turma_alunos (turma_codigo, aluno_matricula, nota1, nota2, nota3) VALUES (?, ?, 0, 0, 0)";
            PreparedStatement insert = conn.prepareStatement(sql);
            insert.setInt(1, turmaCodigo);
            insert.setInt(2, alunoMatricula);
            linhas = insert.executeUpdate();
            insert.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return linhas;
    }
    
    public int lancarNotas(int turmaCodigo, int alunoMatricula, double nota1, double nota2, double nota3) {
        int linhas = -1;
        try {
            Connection conn = Connection();
            String sql = "UPDATE public.tb_turma_alunos SET nota1 = ?, nota2 = ?, nota3 = ? WHERE turma_codigo = ? AND aluno_matricula = ?";
            PreparedStatement update = conn.prepareStatement(sql);
            update.setDouble(1, nota1);
            update.setDouble(2, nota2);
            update.setDouble(3, nota3);
            update.setInt(4, turmaCodigo);
            update.setInt(5, alunoMatricula);
            linhas = update.executeUpdate();
            update.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return linhas;
    }
}