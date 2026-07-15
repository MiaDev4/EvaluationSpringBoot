package isep.dbe6.tic.evaluation.dto;



public record Inscription(
        String nom,
        String email,
        String motPasse,
        String roles
)
{
    @Override
    public String toString() {
        return "Inscription{" +
                "nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", motPass='" + motPasse + '\'' +
                ", roles='" + roles + '\'' +
                '}';
    }
}