package com.test.shopping;

import com.test.shopping.dao.ProductRepository;
import com.test.shopping.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ShoppingApplicationTests {


	@Autowired
	private ProductRepository productRepository;
	@Test
	void contextLoads() {
		int[] nums = {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
		longestOnes(nums, 3);
	}

	public int longestOnes(int[] nums, int k) {
		int start = 0;
		int end = 0;
		int length = 0;
		int maxLength = 0;
		int startk = k;
		int earliestZeroIdx = 0;
		while(end < nums.length){
			if(nums[end] == 1){
				length ++;
				end ++;
			} else if(nums[end] == 0 && k > 0){
				if(k == startk){
					earliestZeroIdx = end;
				}
				length ++;
				end ++;
				k --;
			} else if(nums[end] == 0 && k == 0){
				length -= earliestZeroIdx - start;
				start = earliestZeroIdx + 1;
				k ++ ;
			}
			maxLength = Math.max(length, maxLength);
			System.out.println(length);
			System.out.println(maxLength);

		}
		return maxLength;
	}

}
