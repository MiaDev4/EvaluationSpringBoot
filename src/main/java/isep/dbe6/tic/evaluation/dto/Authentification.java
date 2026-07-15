package isep.dbe6.tic.evaluation.dto;

public record Authentification(
        String email,
        String motPasse
) {
    @Override
    public String toString() {
        return "Authentification{" +
                "email='" + email + '\'' +
                ", password='" + motPasse + '\'' +
                '}';
    }
}
