//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

  int maior = Integer.MIN_VALUE;
  int segundoMaior = Integer.MIN_VALUE;

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       int[] nums = {10,19,20,15,8};

        for(int i = 0; i < nums.length; i++){


            if(nums[i] > maior){

                segundoMaior = maior;
                maior = nums[i];


            }else if(nums[i] > segundoMaior && nums[i] != maior){
                segundoMaior = nums[i];
            }
        }

        System.out.print(segundoMaior);

    }
}