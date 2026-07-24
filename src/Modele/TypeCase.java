package Modele;

public enum TypeCase {
    Engrenage,
    Oasis,
    Mirage,
    Tunnel,
    IdLHelice,
    IdCHelice,
    IdLBoiteVitesse,
    IdCBoiteVitesse,
    IdLCristal,
    IdCCristal,
    IdLSysNav,
    IdCSysNav,
    Piste,
    OeilTempete,
    Tuile,
    Crash,
    Case0,
    CaseEngrenage,
    CaseEau,
    CaseIdC,
    CaseIdL,
    CaseHelice,
    CaseCristal,
    CaseBoiteVitesse,
    CaseSysNav;


    public String toString(){
        switch (this){
            case Tunnel : return "Tunnel";
            case Crash: return  "Crash";
            case Oasis: return "Oasis";
            case Piste: return "Piste";
            case Mirage:return "Mirage";
            case Engrenage: return "Engrenage";
            case IdCBoiteVitesse:; return "Indice Colonne Boite De Vitesse";
            case IdCHelice:return "Indice Colonne Helice";
            case IdCSysNav: return "Indice Colonne Systeme Navigation";
            case IdCCristal:return "Indice Colonne Cristal";
            case IdLHelice:return "Indice Ligne Helice";
            case IdLSysNav: return "Indice Ligne Systeme Navigation";
            case IdLCristal:return "Indice Ligne Cristal";
            case IdLBoiteVitesse:return "Indice Ligne Boite De Vitesse";
            default:return null;
        }
    }
}

