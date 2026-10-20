/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import Beans.Pessoa;
import conexao.Conexao;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

/**
 *
 * @author laboratorio
 */
public class PessoaDAO {
    Conexao conexao;
    Connection conn;

    public PessoaDAO() {
        this.conexao = new Conexao();
        this.conn = conexao.getConexao();
    }
    public void inserir(Pessoa pessoa){
        String sql = "INSERT INTO pessoa(nome,sexo,idioma) VALUES (?, ?, ?)";
        try{
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getSexo());
            stmt.setString(3, pessoa.getIdioma());
            stmt.execute();
        }catch(SQLException e){ 
            System.out.println("Erro ao inserir pessoa" + e.getMessage());
        }
    }
    public Pessoa getPessoa(int id){
        String sql = "SELECT * FROM pessoa WHERE id = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            Pessoa p = new Pessoa();
            
            rs.first();
            p.setId(id);
            p.setNome(rs.getString("nome"));
            p.setSexo(rs.getString("sexo"));
            p.setIdioma(rs.getString("idioma"));
            return p;
        }catch(SQLException ex){
            System.out.println("Erro ao consultar pessoa: " + ex.getMessage());
            return null;
        } 
    }
    public List<Pessoa> getPessoas(){
        String sql = "SELECT * FROM pessoa";
        List<Pessoa> lista = new ArrayList<>();
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Pessoa a = new Pessoa();
                a.setId(rs.getInt("id"));
                a.setNome(rs.getString("nome"));
                a.setSexo(rs.getString("sexo"));
                a.setIdioma(rs.getString("idioma"));
                lista.add(a);
            }
        }catch(SQLException ex){
            System.out.println("Erro ao listar pessoas: " + ex.getMessage());
        }
        return lista;
    }
    public void editar(Pessoa pessoa){
        try{
            String sql = "UPDATE pessoa set nome=?, sexo=?, idioma=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getSexo());
            stmt.setString(3, pessoa.getIdioma());
            stmt.setInt(4, pessoa.getId());
            stmt.execute();
        }catch(SQLException ex){
            System.out.println("Erro ao atualizar pessoa" +ex.getMessage());
        }
    }
    public void excluir(int id){
        try{
            String sql = "DELETE FROM pessoa WHERE id=?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
        }catch(SQLException ex){
            System.out.println("Erro ao excluir pessoa" +ex.getMessage());
        }
    }
    
}
