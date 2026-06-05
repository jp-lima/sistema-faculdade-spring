package com.example.faculdade.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import org.springframework.stereotype.Repository;
import com.example.faculdade.entity.Materia;

@Repository
public class MateriasDao {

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

    public Materia[] consultarMaterias() {
        Materia[] materias = null;
        try {
            Connection conn = Connection();
            Statement query = conn.createStatement();

            ResultSet rsCount = query.executeQuery("SELECT COUNT(*) AS total FROM public.tb_materias");
            int total = 0;
            if (rsCount.next()) {
                total = rsCount.getInt("total");
            }
            rsCount.close();

            materias = new Materia[total];

            ResultSet rs = query.executeQuery("SELECT codigo, nome, ementa FROM public.tb_materias");
            int i = 0;
            while (rs.next()) {
                materias[i] = new Materia(
                    rs.getInt("codigo"),
                    rs.getString("nome"),
                    rs.getString("ementa")
                );
                i++;
            }

            rs.close();
            query.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return materias;
    }

    public Materia consultarMateriaPorCodigo(int codigo) {
        Materia materia = null;
        try {
            Connection conn = Connection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT codigo, nome, ementa FROM public.tb_materias WHERE codigo = ?"
            );
            ps.setInt(1, codigo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                materia = new Materia(
                    rs.getInt("codigo"),
                    rs.getString("nome"),
                    rs.getString("ementa")
                );
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return materia;
    }

    public int adicionarMateria(String nome, String ementa) {
        int linhas = -1;
        try {
            Connection conn = Connection();
            String sql = "INSERT INTO public.tb_materias (nome, ementa) VALUES (?, ?)";
            PreparedStatement insert = conn.prepareStatement(sql);
            insert.setString(1, nome);
            insert.setString(2, ementa);
            linhas = insert.executeUpdate();
            insert.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return linhas;
    }
}