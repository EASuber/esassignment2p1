import java.util.Scanner;

public class GenomeInput {
    static Scanner s1 = new Scanner(System.in);
    private int count = 0;
    public HumanGenome input(){

        if (count == 1) {//it skips the first input.
            s1.nextLine(); //necessary to use the newline that the output creates so it doesn't block user input.
        }
        else{
            count=1;
        }

        //inputs
        System.out.print("Enter your Genome name: ");
        String GenomeName = s1.nextLine();

        System.out.print("How many genes does it have?: ");
        String NumberofGenes = s1.next();

        System.out.print("How many Chromosomes does it have?: ");
        int NumberofChromosomes = s1.nextInt();

        System.out.print("How many cells does it have in the trillion?: ");
        int NumberofCells = s1.nextInt();

        System.out.print("\n");

        return new HumanGenome(GenomeName, NumberofGenes, NumberofChromosomes, NumberofCells);
    }


    public void main(){

        HumanGenome genome1 = input();//input
        genome1.print(); //output
        HumanGenome genome2 = input();
        genome2.print();
        HumanGenome genome3 = input();
        genome3.print();

    }
}

/*
Run 1
Enter your Genome name: Human Gerome
How many genes does it have?: 20000
How many Chromosomes does it have?: 46
How many cells does it have in the trillion?: 39

GenomeName: Human Gerome
NumberofGenes: 20000
NumberofChromosomes: 46
NumberofCells (Trillions): 39

Enter your Genome name: Human Paul
How many genes does it have?: 20000
How many Chromosomes does it have?: 46
How many cells does it have in the trillion?: 40

GenomeName: Human Paul
NumberofGenes: 20000
NumberofChromosomes: 46
NumberofCells (Trillions): 40

Enter your Genome name: Human Mark
How many genes does it have?: 20000
How many Chromosomes does it have?: 46
How many cells does it have in the trillion?: 38

GenomeName: Human Mark
NumberofGenes: 20000
NumberofChromosomes: 46
NumberofCells (Trillions): 38


Process finished with exit code 0
 */