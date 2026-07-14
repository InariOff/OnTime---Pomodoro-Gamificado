package Model;

import DAO.DAO_user;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.Random;
import java.util.List;

public class Pkm {

    private int id;
    private String name;
    @SerializedName("height")
    private int height;
    @SerializedName("weight")
    private int weight;
    private List<TypeSlot> types;
    private Sprites sprites;
    private User usuarioAtual;
    private String descricao;
    DAO_user L_r = new DAO_user();

    public Pkm() {
    }

    public static PkmBuilder getBuilder() {
        return new PkmBuilder();
    }

    public static class PkmBuilder {

        private Pkm pkm = new Pkm();

        public PkmBuilder comId(int id) {
            pkm.id = id;
            return this;
        }

        public PkmBuilder comName(String name) {
            pkm.name = name;
            return this;
        }

        public PkmBuilder comHeight(int height) {
            pkm.height = height;
            return this;
        }

        public PkmBuilder comWeight(int weight) {
            pkm.weight = weight;
            return this;
        }

        public PkmBuilder comTypes(List<TypeSlot> types) {
            pkm.types = types;
            return this;
        }

        public PkmBuilder comSprites(Sprites sprites) {
            pkm.sprites = sprites;
            return this;
        }

        public PkmBuilder comUsuarioAtual(User usuarioAtual) {
            pkm.usuarioAtual = usuarioAtual;
            return this;
        }

        public PkmBuilder comDescricao(String descricao) {
            pkm.descricao = descricao;
            return this;
        }

        public Pkm constroi() {
            return pkm;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    public double getHeight() {
        if (height == 0) {
            return 0.0;
        }
        return height / 10.0;
    }

    public double getWeight() {
        if (weight == 0) {
            return 0.0;
        }
        return weight / 10.0;
    }

    public String getTipo1() {
        if (types != null && types.size() > 0) {
            return TraduzirTipo(types.get(0).getType().getName());
        }
        return "Sem tipo";
    }

    public String getTipo2() {
        if (types != null && types.size() > 1) {
            return TraduzirTipo(types.get(1).getType().getName());
        }
        return null;
    }

    public String getSpriteUrl() {
        if (this.id > 0) {
            return "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/versions/generation-v/black-white/animated/" + this.id + ".gif";
        }
        return null;
    }

    public String getIconUrl() {
        if (sprites != null && sprites.getVersions() != null
                && sprites.getVersions().getGenerationViii() != null
                && sprites.getVersions().getGenerationViii().getIcons() != null) {

            return sprites.getVersions().getGenerationViii().getIcons().getFront_default();
        }
        return null;
    }

    public User getUsuarioAtual() {
        return usuarioAtual;
    }

    public void setUsuarioAtual(User usuarioAtual) {
        this.usuarioAtual = usuarioAtual;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public static class TypeSlot {

        private TypeDetail type;

        public TypeSlot() {
        }

        public TypeSlot(TypeDetail type) {
            this.type = type;
        }

        public TypeDetail getType() {
            return type;
        }
    }

    public static class TypeDetail {

        private String name;

        public TypeDetail() {
        }

        public TypeDetail(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    public static class Sprites {

        private String front_default;
        private Versions versions;

        public String getFront_default() {
            return front_default;
        }

        public Versions getVersions() {
            return versions;
        }
    }

    public static class Versions {

        @SerializedName("generation-viii")
        private GenerationViii generationViii;

        public GenerationViii getGenerationViii() {
            return generationViii;
        }
    }

    public static class GenerationViii {

        private Icons icons;

        public Icons getIcons() {
            return icons;
        }
    }

    public static class Icons {

        private String front_default;

        public String getFront_default() {
            return front_default;
        }
    }

    public static class SpeciesResponse {

        private List<FlavorTextEntry> flavor_text_entries;

        public List<FlavorTextEntry> getFlavorTextEntries() {
            return flavor_text_entries;
        }
    }

    public static class FlavorTextEntry {

        private String flavor_text;
        private Language language;

        public String getFlavorText() {
            return flavor_text;
        }

        public Language getLanguage() {
            return language;
        }
    }

    public static class Language {

        private String name;

        public String getName() {
            return name;
        }
    }

    private String TraduzirTipo(String TipoEng) {
        switch (TipoEng.toLowerCase()) {
            case "normal":
                return "Normal";
            case "fire":
                return "Fogo";
            case "water":
                return "Água";
            case "grass":
                return "Planta";
            case "electric":
                return "Elétrico";
            case "ice":
                return "Gelo";
            case "fighting":
                return "Lutador";
            case "poison":
                return "Venenoso";
            case "ground":
                return "Terrestre";
            case "flying":
                return "Voador";
            case "psychic":
                return "Psíquico";
            case "bug":
                return "Inseto";
            case "rock":
                return "Pedra";
            case "ghost":
                return "Fantasma";
            case "dragon":
                return "Dragão";
            case "dark":
                return "Sombrio";
            case "steel":
                return "Aço";
            case "fairy":
                return "Fada";
            default:
                return TipoEng;
        }
    }

    public Pkm LootBox() {
        if (usuarioAtual.getMoedas() < 3) {
            System.out.println("Erro: Você não tem moedas suficientes! Saldo atual: " + usuarioAtual.getMoedas());
            return null;
        }
        Random random = new Random();
        int idpkm = random.nextInt(152) + 1;
        if (idpkm == 152) {
            idpkm = 778;
        }

        String urlPokemon = "https://pokeapi.co/api/v2/pokemon/" + idpkm;
        String urlSpecies = "https://pokeapi.co/api/v2/pokemon-species/" + idpkm;

        HttpClient client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).build();
        HttpRequest requestPokemon = HttpRequest.newBuilder().uri(URI.create(urlPokemon)).GET().build();
        HttpRequest requestSpecies = HttpRequest.newBuilder().uri(URI.create(urlSpecies)).GET().build();

        try {
            HttpResponse<String> responsePokemon = client.send(requestPokemon, HttpResponse.BodyHandlers.ofString());

            if (responsePokemon.statusCode() == 200) {
                Gson gson = new Gson();
                Pkm p = gson.fromJson(responsePokemon.body(), Pkm.class);

                HttpResponse<String> responseSpecies = client.send(requestSpecies, HttpResponse.BodyHandlers.ofString());

                if (responseSpecies.statusCode() == 200) {
                    SpeciesResponse speciesData = gson.fromJson(responseSpecies.body(), SpeciesResponse.class);

                    for (FlavorTextEntry entry : speciesData.getFlavorTextEntries()) {
                        if (entry.getLanguage().getName().equals("en")) {
                            String descLimpa = entry.getFlavorText().replace("\n", " ").replace("\f", " ").replace("\r", " ");

                            try {
                                String suaApiGoogle = "https://script.google.com/macros/s/AKfycbz4A-nyo-oJwUFCULVEPkIFS4d9Azi034i0mmbdq8LIZfiY0DcxrMdcMzJL8ayx6pLR/exec";
                                
                                String urlTraducao = suaApiGoogle + "?text="
                                        + URLEncoder.encode(descLimpa, StandardCharsets.UTF_8.toString())
                                        + "&source=en&target=pt";

                                HttpRequest requestTraducao = HttpRequest.newBuilder().uri(URI.create(urlTraducao)).GET().build();
                                HttpResponse<String> responseTraducao = client.send(requestTraducao, HttpResponse.BodyHandlers.ofString());

                                if (responseTraducao.statusCode() == 200) {
                                    p.setDescricao(responseTraducao.body());
                                } else {
                                    p.setDescricao(descLimpa);
                                }
                            } catch (Exception e) {
                                System.out.println("Erro ao traduzir: " + e.getMessage());
                                p.setDescricao(descLimpa);
                            }
                            break;
                        }
                    }
                }

                if (p.getDescricao() == null) {
                    p.setDescricao("Descrição não encontrada.");
                }

                User usuarioAtualizado = atualizarMoedas();
                L_r.atualizarUser(usuarioAtualizado);
                p.usuarioAtual = usuarioAtualizado;

                return p;
            } else {
                System.out.println("Erro na API (Pokemon): Código " + responsePokemon.statusCode());
            }

        } catch (Exception e) {
            System.out.println("Falha na conexão: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
        return null;
    }

    private User atualizarMoedas() {
        int saldoAtual = usuarioAtual.getMoedas();
        int novoSaldo = saldoAtual - 3;

        return User.getBuilder()
                .comCpf(usuarioAtual.getCpf())
                .comNome(usuarioAtual.getNome())
                .comEmail(usuarioAtual.getEmail())
                .comCelular(usuarioAtual.getCelular())
                .comPin(usuarioAtual.getPin())
                .comMoedas(novoSaldo)
                .constroi();
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
}