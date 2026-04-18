import java.util.*;
class TrappedWater{
    public static int trappedwater(int[] height){
        int []leftmax = new int[height.length];
        leftmax[0] = height[0];
        for(int i = 1; i < height.length; i++){
            leftmax[i] = Math.max(height[i], leftmax[i-1]);
        }

        int []rightmax = new int[height.length];
        rightmax[height.length - 1] = height[height.length - 1];
        for(int i = height.length - 2; i >=0 ; i--){
            rightmax[i] = Math.max(height[i], rightmax[i+1]);
        }

        int trappedwater = 0;
        for(int i = 0; i < height.length; i++){
            int waterlevel = Math.min(leftmax[i], rightmax[i]);
            trappedwater += waterlevel - height[i];
        }
        return trappedwater;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size of array:- ");
        int n = sc.nextInt();
        int []arr = new int[n];
        System.out.println("Enter Heights of the Buildings:- ");
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter Width of the Buildings:- ");
        int w = sc.nextInt();
        System.out.println("Trapped Water:- " + trappedwater(arr) * w);
        sc.close();
    }
}
