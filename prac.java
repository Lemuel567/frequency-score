public class prac {

    public static void main(String[] args) {

        int[] skills = {2, 3, 4, 3, 5, 3, 4, 5, 2, 2, 3, 3, 4, 5, 1, 2, 4, 1, 2, 5};
        int[] freq = {0,0,0,0,0,0};


        for(int i = 0; i < skills.length; i++){

            freq[skills[i]]++;


        }

        int[] skills2 = {1,2,3,4,5};

        for(int i = 0; i < skills2.length-1; i++){
            for(int j = i + 1; j < skills2.length; j++){
                if(freq[skills2[i]] < freq[skills2[j]]){
                   int  temp = skills2[i];
                    skills2[i] = skills2[j];
                    skills2[j] = temp;
                }
            }

            System.out.println();

        }
        System.out.println("Rating  Frequency");

        for(int i = 0; i < skills2.length; i++){
            System.out.println(skills2[i] + "        " + freq[skills2[i]]);
        }

    }
}
