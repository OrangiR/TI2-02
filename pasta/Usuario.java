package pasta;
public class Usuario {

    private String codigo;
    private String login;
    private String senha;
    private String sexo;

    public Usuario() {
    }

    public Usuario(String codigo, String login, String senha, String sexo) {
        this.codigo = codigo;
        this.login = login;
        this.senha = senha;
        this.sexo = sexo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "Código: " + codigo
                + " | Login: " + login
                + " | Senha: " + senha
                + " | Sexo: " + sexo;
    }
}