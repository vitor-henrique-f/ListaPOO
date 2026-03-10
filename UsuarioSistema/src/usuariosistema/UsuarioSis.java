
package usuariosistema;

public class UsuarioSis {
    
    private String nome;
    private String email;
    private String senha;
    private String nivelAcesso;

    public UsuarioSis(String nome, String email, String senha, String nivelAcesso) {
        this.nome = nome;
        this.email = email;
        setSenha(senha);
        this.nivelAcesso = nivelAcesso;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public String getNivelAcesso() {
        return nivelAcesso;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNivelAcesso(String nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }

    public void setSenha(String senha) {
        if (senha.length() >= 6) {
            this.senha = senha;
        } else {
            System.out.println("Erro: a senha deve ter pelo menos 6 caracteres.");
        }
    
}
