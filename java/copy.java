class main 
{
    public static void main (String [] args)
    {
        int arr1 [] = {10,20,10,30,20,40};
        int size = arr1.length;
        int arr2 []= new int [size];
        int arr2_index=0;
        for(int i=0; i<size; i++)
        {
            boolean flag =  true;
            for(int j=0; j<arr2_index; j++)
            {
                if(arr1[i]==arr2[j])
                {
                    flag = true;
                    break;
                }
            }
                if(!flag)
                {
                    arr2[i]=arr1[i];
                    arr2_index++;
                }
            
        }
        for(int temp:arr2){
            System.out.println(temp);
        
        }
    }
}