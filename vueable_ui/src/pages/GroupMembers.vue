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
            <groupMember-table
            v-if="groupMembers && groupMembers.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:groupMembers="groupMembers"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-group-members="getAllGroupMembers"
             >

            </groupMember-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import GroupMemberTable from "@/components/GroupMemberTable";
import GroupMemberService from "../services/GroupMemberService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    GroupMemberTable,
  },
  data() {
    return {
      groupMembers: [],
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
    async getAllGroupMembers(sortBy='groupMemberId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await GroupMemberService.getAllGroupMembers(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.groupMembers.length) {
					this.groupMembers = response.data.groupMembers;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching groupMembers:", error);
        }
        
      } catch (error) {
        console.error("Error fetching groupMember details:", error);
      }
    },
  },
  mounted() {
    this.getAllGroupMembers();
  },
  created() {
    this.$root.$on('searchQueryForGroupMembersChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllGroupMembers();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllGroupMembers('groupMemberId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
