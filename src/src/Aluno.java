package src;
import java.util.List;

public class Aluno {
	
    private int id;
    private String name;
    private List<Integer> emailIds;
    private List<Integer> responsibles; 

    public Aluno(int id, String name, List<Integer> emailIds, List<Integer> responsibles) {
        this.id = id;
        this.name = name;
        this.emailIds = emailIds;
        this.responsibles = responsibles;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Integer> getEmailIds() { return emailIds; }
    public List<Integer> getResponsibles() { return responsibles; }
}

