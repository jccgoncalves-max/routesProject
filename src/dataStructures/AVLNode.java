package dataStructures;
/**
 * AVL Tree Node
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
class AVLNode<E> extends BTNode<E> {
    // Height of the node
    int height;

    public AVLNode(E elem) {
        super(elem);
        height=0;
    }

    AVLNode(E elem, AVLNode<E> parent) {
        super(elem, parent);
        this.height = 0;
    }
    //TODO: Left as an exercise.

   public int getHeight(){
        return height;
   }

   public void setHeight(int height){
        this.height = height;
   }

   public void updateHeight(){

        int leftHeight = getLeftChild() != null ? ((AVLNode<E>)getLeftChild()).getHeight() : -1;
        int rightHeight = getRightChild() != null ? ((AVLNode<E>) getRightChild()).getHeight() : -1;

        setHeight(1 + Math.max(leftHeight,rightHeight));
   }

   public boolean isBalanced(){

       int leftHeight = (getLeftChild() != null) ? ((AVLNode<E>) getLeftChild()).getHeight() : -1;
       int rightHeight = (getRightChild() != null) ? ((AVLNode<E>) getRightChild()).getHeight() : -1;

       return Math.abs(leftHeight - rightHeight) <= 1;


   }

   public BTNode<E> tallerChild(){
       int leftHeight = (getLeftChild() != null) ? ((AVLNode<E>) getLeftChild()).getHeight() : -1;
       int rightHeight = (getRightChild() != null) ? ((AVLNode<E>) getRightChild()).getHeight() : -1;

       if (leftHeight > rightHeight) {
           return (BTNode<E>) getLeftChild();
       }
       if (rightHeight > leftHeight) {
           return(BTNode<E>) getRightChild();
       }
       // Em caso de empate na altura:
       BTNode<E> parent = (BTNode<E>) getParent();
       if (parent == null) { // Se for a raiz
           return (BTNode<E>) getLeftChild();
       }
       if (this == parent.getLeftChild()) {
           return (BTNode<E>) getLeftChild();
       } else {
           return (BTNode<E>) getRightChild();
       }
   }


    
}
