package com.example.faculdade.dao; 

import java.sql.DriverManager;
import java.awt.List;
import java.sql.Connection;
import com.example.faculdade.entity.Aluno;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import org.springframework.stereotype.Repository; 

@Repository
public class AlunosDao{


	public Connection Connection(){
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection(
	                "jdbc:postgresql://localhost:5432/faculdade",
	                "postgres",
	                "Vitor2601"
	            );
	        
	        return conn;
		}
		catch (Exception e) {
			System.out.println("##### Erro de conexão #####");
			System.out.println(e.getMessage());
	        return null;
        }
	}

  public Aluno[] consultarAlunos(){
    Aluno[] alunos = null; 
    try{
			Connection conn = Connection();
			Statement query = conn.createStatement();
			ResultSet rsCount = query.executeQuery("SELECT COUNT(*) AS total FROM public.tb_alunos");
            int total = 0;

            if (rsCount.next()) {
                total = rsCount.getInt("total");
            }
            
            rsCount.close();
            
            //Cria efetivamente o Array de retorno
            alunos = new Aluno[total];
            
			ResultSet rs = query.executeQuery("SELECT nome,matricula, media, materias, endereco,criado_em  FROM public.tb_alunos");
			
			int i = 0;
			while (rs.next()) {

                java.sql.Array materiasArray = rs.getArray("materias");
                String[] materias = (String[]) materiasArray.getArray();
                alunos[i] = new Aluno(
                    rs.getString("nome"),
                    rs.getString("endereco"),
                    rs.getInt("matricula"),
                    rs.getDouble("media"), 
                    materias, 
                    rs.getString("criado_em")
                );
                i++;
            }
			
			rs.close();
			query.close();
			conn.close();

    }catch(Exception e){
			e.printStackTrace();
    }

    return alunos; 

  }

  public int adicionarAluno(String nome,  String endereco  ){
  
		int linhas = -1;
		
		try {
			Connection conn = Connection();
			Statement query = conn.createStatement();
			
			ResultSet rs = query.executeQuery("select max(matricula)+1 as matricula from public.tb_alunos");
	        
	        int matricula = -1;
	    	while (rs.next()) {
	        	matricula = rs.getInt("matricula");
	    	}
	    	
	    	query.close();
	    	
	    	String sql = " INSERT INTO public.tb_alunos (matricula, nome, endereco, media, materias) VALUES (?, ?, ?, 0, ARRAY[]::VARCHAR[])";
	        PreparedStatement insert = conn.prepareStatement(sql);
	        
	        insert.setInt(1, matricula);
	        insert.setString(2, nome);
	        insert.setString(3, endereco);
	
	        linhas = insert.executeUpdate();
	        
	        insert.close();
	        conn.close();
	    	
		}
		catch (Exception e) {
			 e.printStackTrace();
        }

    return linhas;


  }


  public Aluno consultarAlunoPorMatricula(int matricula) {
	    Aluno aluno = null;
	    try {
	        Connection conn = Connection();
	        PreparedStatement ps = conn.prepareStatement(
	            "SELECT nome, endereco, matricula, media, materias, criado_em FROM public.tb_alunos WHERE matricula = ?"
	        );
	        ps.setInt(1, matricula);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            java.sql.Array materiasArray = rs.getArray("materias");
	            String[] materias = (String[]) materiasArray.getArray();
	            aluno = new Aluno(
	                rs.getString("nome"),
	                rs.getString("endereco"),
	                rs.getInt("matricula"),
	                rs.getDouble("media"),
	                materias,
	                rs.getString("criado_em")
	            );
	        }

	        rs.close();
	        ps.close();
	        conn.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return aluno;
	}

}
