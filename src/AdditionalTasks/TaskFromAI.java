package AdditionalTasks;

public class TaskFromAI {
    public static void main(String[] args) {
        int [][] matrix = {
                {12,2,31},
                {41,51,62},
                {73,23,9}
        };
        int[]array={42,21,3,24,8,3,1};
        //I wrote 2 method to sort arrays manually
        manualSortForMultDimenArr(matrix);
        System.out.println(matrix[0][0]);//Prints 2
        manualArraySort(array);
        System.out.println(array[0]);//Prints 1
    }

    public static void manualArraySort(int[] array){
        int tempoNum;
        for (int i = 0; i <array.length ; i++) {
            for (int j = i; j < array.length-1 ; j++) {
                if(array[i]>array[j+1]){
                    tempoNum = array[i];
                    array[i] = array[j+1];
                    array[j+1]=tempoNum;
                }
            }
        }
    }
    public static void manualSortForMultDimenArr(int[][]matrix){
        //works also for jagged arrays

        int matrixLength = 0;
        for(int [] array : matrix){
            for(int element : array){
                matrixLength++;
            }
        }

        int[] fullArray = new int[matrixLength];
        int counter=0;
        for(int [] array : matrix){
            for(int element : array){
                fullArray[counter]=element;
                counter++;
            }
        }
        counter=0;
        manualArraySort(fullArray);
        for (int i = 0; i <matrix.length ; i++) {
            for (int j = 0; j <matrix[i].length ; j++) {
                matrix[i][j]=fullArray[counter];
                counter++;
            }
        }
    }
}



