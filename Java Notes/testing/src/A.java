class FindPeak{

    FindPeak(int[] A, int n ){
        if(A[n / 2] >= A[n / 2] - 1 && A[n/2] >= A[n/2]+1){
            System.out.println(n/2);
        } else if(A[n/2+1]> A[n/2]){
            return FindPeak(A, n/2+1);
        } else if (A[n/2-1] > A[n/2]){
            return FindPeak(A,n/2-1 );
        }
    }

}
