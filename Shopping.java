public class Shopping {
    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    public Shopping(String nome, Endereco endereco, int capacidadeLojas) {
        this.nome = nome;
        this.endereco = endereco;
        this.lojas = new Loja[capacidadeLojas];
    }

    public boolean insereLoja(Loja loja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] == null) {
                lojas[i] = loja;
                return true;
            }
        }
        return false;
    }

    public boolean removeLoja(String nomeLoja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null && lojas[i].getNome().equals(nomeLoja)) {
                lojas[i] = null;
                return true;
            }
        }
        return false;
    }

    public int quantidadeLojasPorTipo(String tipoLoja) {
        int count = 0;
        for (Loja loja : lojas) {
            if (loja == null) continue;
            switch (tipoLoja) {
                case "Cosmetico":
                case "Cosmético":
                    if (loja instanceof Cosmetico) count++;
                    break;
                case "Vestuario":
                case "Vestuário":
                    if (loja instanceof Vestuario) count++;
                    break;
                case "Bijuteria":
                    if (loja instanceof Bijuteria) count++;
                    break;
                case "Alimentacao":
                case "Alimentação":
                    if (loja instanceof Alimentacao) count++;
                    break;
                case "Informatica":
                case "Informática":
                    if (loja instanceof Informatica) count++;
                    break;
                default:
                    return -1;
            }
        }
        return count;
    }

    public Informatica lojaSeguroMaisCaro() {
        Informatica maisCara = null;
        for (Loja loja : lojas) {
            if (loja instanceof Informatica) {
                Informatica inf = (Informatica) loja;
                if (maisCara == null || inf.getSeguroEletronicos() > maisCara.getSeguroEletronicos()) {
                    maisCara = inf;
                }
            }
        }
        return maisCara;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Loja[] getLojas() {
        return lojas;
    }

    public void setLojas(Loja[] lojas) {
        this.lojas = lojas;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Shopping: ").append(nome).append(" | Endereço: ").append(endereco).append("\nLojas:\n");
        for (Loja l : lojas) {
            if (l != null) sb.append("  - ").append(l.getNome()).append("\n");
        }
        return sb.toString();
    }
}
