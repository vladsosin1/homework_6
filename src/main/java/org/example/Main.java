
void main() {
    String [] words = {"привет", "ПОКА", "гипербола"};

    String result1  = words[0];
    String firstWord = result1.toUpperCase();
    System.out.println(firstWord);

    String result2  = words[1];
    String secondWord = result2.toLowerCase();
    System.out.println(secondWord);

    String result3 = words[2];
    StringBuilder thirdWord = new StringBuilder(result3);
    thirdWord.replace(2,2,"О");
    thirdWord.insert(3, " ");
    System.out.println(thirdWord);

}