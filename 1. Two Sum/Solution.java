import java.util.Arrays;

public class Solution {
  public static void main(String[] args) {

    int[] nums = { 3, 2, 4 };
    int target = 6;

    int[] resultado = Solution.twoSum(nums, target);

    System.out.println(Arrays.toString(resultado));

  }

  public static int[] twoSum(int[] nums, int target) {

    int[] resultados = new int[2];
    boolean chave = false;

    for (int i = 0; i < nums.length; i++) {
      for (int j = 1; j < nums.length; j++) {
        // tem que verificar aqui porque ele nao pode somar a mesma casa duas vezes (tipo somar a casa [0] com a casa [0])
        if (i == j){
          continue;
        } else {
          if (nums[i] + nums[j] == target) {
            resultados[0] = i;
            resultados[1] = j;
            chave = true;
          }
        }
      }
      if (chave){
        break;
      }
    }

    return resultados;

  }
}
