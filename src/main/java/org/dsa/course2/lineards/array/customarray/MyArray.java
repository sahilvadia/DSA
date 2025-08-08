package org.dsa.course2.lineards.array.customarray;


public class MyArray {

    private int[] items;
    private int currentIndex;

    public MyArray(int initialSize) {
        this.items = new int[initialSize];
        this.currentIndex = 0;
    }

    public int length(){
        return  this.items.length;
    }
    public void insert(int value) {
        if(this.currentIndex == items.length) {
            int[] temp = new int[items.length*2];
            for(int i=0; i<this.currentIndex; i++){
                temp[i] = this.items[i];
            }

            this.items = temp;
        }
        this.items[currentIndex] = value;
        currentIndex++;
    }

    public int indexOf(int value){
       for (int i = 0; i < this.items.length; i++) {
            if (this.items[i] == value) return i;
        }
        return -1;
    }

    public void removeAt(int index){
        if(index>this.currentIndex) throw new RuntimeException("Array Out of Bound");

        for(int i=index; i<=this.currentIndex-1; i++){
            this.items[i] = this.items[i+1];
        }
        currentIndex--;
    }

    public void remove(int value) {
        int index = indexOf(value);
        for (int i = index; i < this.currentIndex - 1; i++) {
            this.items[i] = this.items[i + 1];
        }
        currentIndex--;
    }


    public int max(){
        int max = items[0];
        for(int i=1; i<currentIndex; i++){
            if(items[i]>max){
                max = items[i];
            }
        }
        return max;
    }

    public int min(){
        int min = items[0];
        for(int i=1; i<currentIndex; i++){
            if (items[i]<min){
                min = items[i];
            }
        }
        return min;
    }

    public int sum(){
        int sum =0;
        for(int i=0; i<currentIndex; i++){
            sum+=items[i];
        }
        return sum;
    }

    public void reverse(){
        int mid = this.currentIndex/2;  //O(1)
        for(int i=0; i<mid; i++){ //O(log n)
            int left = items[i];    //O(1)
            int right = items[this.currentIndex - 1 - i]; //O(1)

            items[i]=right; //O(1)
            items[this.currentIndex-1-i]=left; //O(1)
        }

    }


    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append("[");
        for (int i=0; i<this.currentIndex; i++) {
            str.append(items[i]).append(", ");
        }
        str.append("\b").append("\b").append("]");
        return str.toString();
    }
}


