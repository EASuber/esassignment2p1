
/*
        Ethan Suber
        F25 CIS D035A 11Y, 62Z Java Programming
        10/26/25
        10/24/25
*/

public class HumanGenome {

    private String GenomeName;
    private String NumberofGenes;
    private int NumberofChromosomes;
    private int NumberofCells;

    HumanGenome(String GenomeName, String NumberofGenes, int NumberofChromosomes, int NumberofCells){
        this.GenomeName = GenomeName;
        this.NumberofGenes = NumberofGenes;
        this.NumberofChromosomes = NumberofChromosomes;
        this.NumberofCells = NumberofCells;
    }

    HumanGenome(){
        this.GenomeName = "";
        this.NumberofGenes = "";
        this.NumberofChromosomes = 0;
        this.NumberofCells = 0;
    }
    public void setGenomeName (String GenomeName){
        this.GenomeName = GenomeName;
    }
    public void setNumberofGenes(String NumberofGenes){
        this.NumberofGenes = NumberofGenes;
    }
    public void setNumberofChromosomes(int NumberofChromosomes){
        this.NumberofChromosomes = NumberofChromosomes;
    }
    public void setNumberofCells (int NumberofCells){
        this.NumberofCells = NumberofCells;
    }

    public String getGenomeName(){
        return GenomeName;
    }
    public String getNumberofGenes(){
        return NumberofGenes;
    }
    public int getNumberofChromosomes(){
        return NumberofChromosomes;
    }
    public int getNumberofCells(){
        return NumberofCells;
    }

    public void print(){

        System.out.printf("GenomeName: %s\n" , GenomeName);
        System.out.printf("NumberofGenes: %s\n", NumberofGenes);
        System.out.printf("NumberofChromosomes: %d\n", NumberofChromosomes);
        System.out.printf("NumberofCells (Trillions): %d\n\n", NumberofCells);

    }


}
