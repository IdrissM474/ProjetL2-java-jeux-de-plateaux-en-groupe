package Modele;

public class CarteEquipement {
    private TypeEquipement capacite;

    public CarteEquipement(TypeEquipement e ){
        this.capacite = e;
    }

    public TypeEquipement getCapacite(){
        return this.capacite;
    }

}
