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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length ==0){
            return null;
        }
        int lo = 0;
        int hi = lists.length - 1;
        return mergeKLists(lists, lo, hi);
    }

    public ListNode mergeKLists(ListNode[] lists, int lo, int hi) {
        if(lo > hi){
            return null;
        }
        if(lo == hi){
            return lists[lo];
        }
        int mid = lo + (hi - lo) / 2;
        ListNode a = mergeKLists(lists, lo, mid);
        ListNode b = mergeKLists(lists, mid + 1, hi);
        return mergeTwoLists(a,b);
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null){
            return list2;
        }
        if(list2 == null){
            return list1;
        }
        ListNode dummy = new ListNode();
        ListNode resHead = dummy;
        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                resHead.next = list1;
                list1 = list1.next;
            }
            else {
                resHead.next = list2;
                list2 = list2.next;
            }
            resHead = resHead.next;
        }

        if(list1 != null){
            resHead.next = list1;
        }

        if(list2 != null){
            resHead.next = list2;
        }
        return dummy.next;
    }

    
}
