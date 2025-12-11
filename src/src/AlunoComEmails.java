package src;

import java.util.List;

public class AlunoComEmails {
	
    private int id;
    private String name;
    private List<Email> emails;
    private List<Integer> responsibles;

    public AlunoComEmails(Aluno aluno, List<Email> emails) {
        this.id = aluno.getId();
        this.name = aluno.getName();
        this.emails = emails;
        this.responsibles = aluno.getResponsibles();
    }

    @Override
    public String toString() {
        return "\nAluno: " + name +
        "\nEmails: " + emails +
        "\nResponsáveis IDs: " + responsibles +
        "\n--------------------------------";
    }
}