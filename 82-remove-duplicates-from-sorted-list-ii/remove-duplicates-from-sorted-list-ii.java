/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ArrayList<Integer>ll=new ArrayList<>();
        while(head!=null){
            ll.add(head.val);
            head=head.next;
        }
        ArrayList<Integer>ans=new ArrayList<>();
        for(int i=0;i<ll.size();i++){
            boolean found=false;
            if(i>0&&ll.get(i)==ll.get(i-1)) found=true;
            for(int j=i+1;j<ll.size();j++){
            if(ll.get(i)==ll.get(j)) found=true;
            }
            if(!found) ans.add(ll.get(i));
        }
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        for(int val:ans){
            curr.next=new ListNode(val);
            curr=curr.next;
        }
        return dummy.next;
    }
}