package Hashmap;
import java.util.LinkedList;
class Hashmap{

     static class MyHashmap<K, V>{
        public static final int DEFAULT_CAPACITY = 4;
        public static final float DEFAULT_LOAD_FACTOR = 0.75f;

        private class Node{
            K Key;
            V Value;
            Node(K Key, V Value){
                this.Key = Key;
                this.Value = Value;
            }
        }
        private int n;
        private LinkedList<Node>[] buckets;

        public void initbuckets(int N){
            buckets = new LinkedList[N];
            for(int i=0;i<buckets.length;i++){
                buckets[i] = new LinkedList<>();
            }
        }

        private int hashFunc(K Key){
            int hc = Key.hashCode();
            return (Math.abs(hc)) % buckets.length;
        }

       

        // SearchInBucket will Traverse the whole LinkedList to identity that Key is there or nor,if is not then return -1 or if there then return index; //
        private int SearchInBucket(LinkedList<Node> ll,K Key){
            for(int i=0;i<ll.size();i++){
                if(ll.get(i).Key == Key){
                    return i;
                }
            }
            return -1;
        }


        public void Myhashmap(){
            initbuckets(DEFAULT_CAPACITY);
        }

        private void rehash(){
            LinkedList<Node>[] oldBuckets = buckets;
            initbuckets(oldBuckets.length * 2);
            n = 0;
            for(var bucket: oldBuckets){
                for(var node: bucket){
                    put(node.Key,node.Value);
                }
            }
        }

        public int size(){ // It will return no.of Entries of the Hashmap 
            return n;
        }

        public void put(K Key,V Value){  // It will Insert/update the value
            int bi = hashFunc(Key);
            LinkedList<Node> CurrBucket = buckets[bi];
            int ei = SearchInBucket(CurrBucket,Key);
            if(ei == -1){  //means Key are not there
                Node node = new Node(Key, Value);
                CurrBucket.add(node);
                n++;
            } else {
                Node CurrNode = CurrBucket.get(ei);
                CurrNode.Value = Value;
            }
            if(n >= buckets.length * DEFAULT_LOAD_FACTOR){
                rehash();
            }
        }

        public V get(K Key){  // It will return the value of get element
            int bi = hashFunc(Key);
            LinkedList<Node> CurrBucket = buckets[bi];
            int ei = SearchInBucket(CurrBucket, Key);
            if(ei != -1){  //means Key are there
                Node Currnode = CurrBucket.get(ei);
                return Currnode.Value;
            } else {
                return null;
            }
             
        }

        public V remove(K Key){  // It will return the value of removed element
            int bi = hashFunc(Key);
             LinkedList<Node> CurrBucket = buckets[bi];
             int ei = SearchInBucket(CurrBucket, Key);
             if(ei != -1){
                Node CurrNode = CurrBucket.get(ei);
                V val = CurrNode.Value;
                CurrBucket.remove(ei);
                n--;
                return val;
             } else {
                return null;
             }
        }
    }
    
    public static void main(String[] args) {
        MyHashmap<String, Integer> mp = new MyHashmap<>();
        // Testing put
        mp.put("a", 1);
        mp.put("b", 2);
        mp.put("c", 3);

        // Checking the size of it
        System.out.println(mp.size());

    }
}