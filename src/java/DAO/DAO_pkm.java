package DAO;

import Model.User;
import Model.Pkm;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Util.Conexao;
import com.google.gson.Gson;

public class DAO_pkm {

    public boolean inserirpkm(Pkm p) throws Exception {
        Connection con = Conexao.getConexao();

        String SQL = "insert into pokemon (id_Dex, nome, altura, peso, tipo1, tipo2, sprite_url, icon_url, descricao, cpf_treinador) "
                + "values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement comando = con.prepareStatement(SQL);

        comando.setInt(1, p.getId());
        comando.setString(2, p.getName());
        comando.setDouble(3, p.getHeight() * 10.0);
        comando.setDouble(4, p.getWeight() * 10.0);
        comando.setString(5, p.getTipo1());
        comando.setString(6, p.getTipo2());
        comando.setString(7, p.getSpriteUrl());
        comando.setString(8, p.getIconUrl());
        comando.setString(9, p.getDescricao());

        if (p.getUsuarioAtual() != null && p.getUsuarioAtual().getCpf() != null) {
            comando.setString(10, p.getUsuarioAtual().getCpf());
        } else {
            comando.setNull(10, java.sql.Types.VARCHAR);
        }

        boolean verificar = comando.executeUpdate() > 0;
        con.close();
        return verificar;
    }

    public List<Pkm> consultarPkmPorCpf(String cpf) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();

        String SQL = "select * from pokemon where cpf_treinador = ?";

        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, cpf);

        ResultSet rs = comando.executeQuery();
        List<Pkm> l_pkm = new ArrayList<Pkm>();
        Gson gson = new Gson();

        while (rs.next()) {
            List<Pkm.TypeSlot> listaDeTipos = new ArrayList<>();
            String tipo1Str = rs.getString("tipo1");
            String tipo2Str = rs.getString("tipo2");

            if (tipo1Str != null && !tipo1Str.trim().isEmpty()) {
                Pkm.TypeDetail detail1 = new Pkm.TypeDetail(tipo1Str);
                Pkm.TypeSlot slot1 = new Pkm.TypeSlot(detail1);
                listaDeTipos.add(slot1);
            }

            if (tipo2Str != null && !tipo2Str.trim().isEmpty()) {
                Pkm.TypeDetail detail2 = new Pkm.TypeDetail(tipo2Str);
                Pkm.TypeSlot slot2 = new Pkm.TypeSlot(detail2);
                listaDeTipos.add(slot2);
            }

            String spriteBanco = rs.getString("sprite_url");
            String iconBanco = rs.getString("icon_url");
            String jsonSprites = String.format(
                    "{\"front_default\":\"%s\", \"versions\":{\"generation-viii\":{\"icons\":{\"front_default\":\"%s\"}}}}",
                    spriteBanco != null ? spriteBanco : "",
                    iconBanco != null ? iconBanco : ""
            );

            Pkm.Sprites spritesCarregados = gson.fromJson(jsonSprites, Pkm.Sprites.class);

            Pkm p = Pkm.getBuilder()
                    .comId(rs.getInt("id_Dex"))
                    .comName(rs.getString("nome"))
                    .comHeight(rs.getInt("altura"))
                    .comWeight(rs.getInt("peso"))
                    .comTypes(listaDeTipos)
                    .comSprites(spritesCarregados)
                    .comDescricao(rs.getString("descricao")) 
                    .constroi();

            l_pkm.add(p);
        }

        con.close();
        return l_pkm;
    }

}