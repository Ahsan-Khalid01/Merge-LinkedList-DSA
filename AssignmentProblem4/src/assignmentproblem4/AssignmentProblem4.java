/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package assignmentproblem4;

/**
 *
 * @author Ahsan Khalid
 */
public class AssignmentProblem4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    

        LinkedListMerge firstList  = new LinkedListMerge();
        LinkedListMerge secondList = new LinkedListMerge();

      
        firstList.addNode(1);
        firstList.addNode(2);
        firstList.addNode(3);

  
        secondList.addNode(4);
        secondList.addNode(5);
        secondList.addNode(6);
        System.out.println("================================================");
        System.out.println("Problem 4: Merge Two Singly Linked Lists \n");
        System.out.print("First List    : ");
        firstList.printList();

        System.out.print("Second List   : ");
        secondList.printList();

        firstList.mergeList(secondList);

        System.out.print("\nMerged List   : ");
        firstList.printList();
        System.out.println("================================================");
    }

    
}
