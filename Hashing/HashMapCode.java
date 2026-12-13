import.java.util.*;

public class HashMapCode {
     Static class HashMap<K,V>{
        Private class Node{
            K key;
            V value;

            public Node(K key , V value){
                this.key=key;
                this.value=value;
            }
        }

            private int size;
            private LinkedList<Node> []bucket;

            @suppressWarnings("unchecked")

            public HashMap(){
                this.size=0;

                this.bucket= new LinkedList[4];

                for(int i=0 ; i<size ; i++){
                    this.bucket[i]= new LinkedList<>();
                }
            }
            
            public int searchinLL(K key , int bi){
                  
                  LinkedList<Node> ll = bucket[bi];
                  int di=0;
                  for(int i=0 ; i < ll .size ; i++){
                    Node node = ll.get(i);
                    if(node.key==key){
                         di;
                    }
                    di++
                  }
                  return -1;

            }

            public int hashfn(K key){
                int hc= key.hashCode();
                return Math.abs(hc) % bucket.length;
            }



            public void put(K key , V value){

                int bi=hashfn(Key);
                int di= searchInLL(key);   //valid or -1

                if(di!=-1){
                    Node node = bucket[bi].get(di);
                    node.value= value; 
                }

                else{
                    Node node = new Node(key , value);
                    bucket[bi].add(node);\
                    size++;
                }

                if((double)size/bucket.length > 2.0){
                    rehash();
                }

            }

            public V get(K key){
                int bi=hashfn(key);
                int di= searchInLL(key , bi);
                if(di!=-1){
                    Node node = bucket[bi].get(di);
                    return node.value;
                }
                else{
                    return null;
                }
            }
            

            



            





        
     } 

   


    public static void main(String[] args) {

        System.out.println("Hello World!");

        System.out.println("I am learning Java.");
    }
}