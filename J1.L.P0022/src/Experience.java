/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vumin
 */
public class Experience extends Candidate {
    private int expInYear;
    private String proSkill;
    
    public Experience() {
        super();
    }
    
    public Experience(String id, String firstName, String lastName, String birthDate, String address, String phone, String email, int candidateType, int expInYear, String proSkill) {
        super(id, firstName, lastName, birthDate, address, phone, email, candidateType);
        this.expInYear = expInYear;
        this.proSkill = proSkill;
    }

    public int getExpInYear() {
        return expInYear;
    }

    public void setExpInYear(int expInYear) {
        this.expInYear = expInYear;
    }

    public String getProSkill() {
        return proSkill;
    }

    public void setProSkill(String proSkill) {
        this.proSkill = proSkill;
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(" | Exp: %d years | Skill: %s",
                expInYear, proSkill);
    }    
}
