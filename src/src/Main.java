package src;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // LISTA DE E-MAILS 
        List<Email> emails = List.of(
            new Email(1, "teste3@diarioescola.com.br"),
            new Email(2, "teste2@diarioescola.com.br"),
            new Email(3, "teste1@diarioescola.com.br"),
            new Email(4, "teste4@diarioescola.com.br"),
            new Email(5, "teste5@diarioescola.com.br"),
            new Email(6, "teste6@diarioescola.com.br")
        );

        // LISTA DE ALUNOS 
        List<Aluno> alunos = List.of(
            new Aluno(1, "Aluno teste 1", List.of(3), List.of(2,1)),
            new Aluno(2, "Aluno teste 2", List.of(2), List.of(2,3)),
            new Aluno(3, "Aluno teste 3", List.of(1), List.of(3))
        );

        Map<Integer, Email> emailIndex = new HashMap<>();

        for (Email email : emails) {
            emailIndex.put(email.getId(), email);
        }

        // LISTA FINAL
        List<AlunoComEmails> resultadoFinal = new ArrayList<>();

        for (Aluno aluno : alunos) {

            List<Email> resolvedEmails = new ArrayList<>();

            for (Integer emailId : aluno.getEmailIds()) {

                Email emailObj = emailIndex.get(emailId);

                if (emailObj != null) {
                    resolvedEmails.add(emailObj);
                }
            }

            AlunoComEmails alunoFinal = new AlunoComEmails(aluno, resolvedEmails);
            resultadoFinal.add(alunoFinal);
        }

        // ----------- EXIBIR OBJETO FINAL PRONTO ----------------
        for (AlunoComEmails aluno : resultadoFinal) {
            System.out.println(aluno);
        }
    }
}
