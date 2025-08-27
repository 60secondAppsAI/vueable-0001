<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <friendRequest-table
            v-if="friendRequests && friendRequests.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:friendRequests="friendRequests"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-friend-requests="getAllFriendRequests"
             >

            </friendRequest-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import FriendRequestTable from "@/components/FriendRequestTable";
import FriendRequestService from "../services/FriendRequestService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    FriendRequestTable,
  },
  data() {
    return {
      friendRequests: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllFriendRequests(sortBy='friendRequestId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await FriendRequestService.getAllFriendRequests(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.friendRequests.length) {
					this.friendRequests = response.data.friendRequests;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching friendRequests:", error);
        }
        
      } catch (error) {
        console.error("Error fetching friendRequest details:", error);
      }
    },
  },
  mounted() {
    this.getAllFriendRequests();
  },
  created() {
    this.$root.$on('searchQueryForFriendRequestsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllFriendRequests();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllFriendRequests('friendRequestId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
