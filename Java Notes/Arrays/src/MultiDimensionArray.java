public class MultiDimensionArray {
    public static void main(String[] args) {
        int [][] grid = { {1,2,3}, {2,4}, {3}};

        String [][] texts = new String[2][3]; //this will create {{null, null, null}, {null, null, null}}

        for(int row = 0; row < grid.length; row=row+1){
            for(int col =0; col<grid[row].length; col=col+1 ){
                System.out.print(grid[row][col] + "\t");
            }
            System.out.println();
        }
    }
}
