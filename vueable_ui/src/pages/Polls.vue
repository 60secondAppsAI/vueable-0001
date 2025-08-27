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
            <poll-table
            v-if="polls && polls.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:polls="polls"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-polls="getAllPolls"
             >

            </poll-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PollTable from "@/components/PollTable";
import PollService from "../services/PollService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PollTable,
  },
  data() {
    return {
      polls: [],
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
    async getAllPolls(sortBy='pollId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PollService.getAllPolls(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.polls.length) {
					this.polls = response.data.polls;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching polls:", error);
        }
        
      } catch (error) {
        console.error("Error fetching poll details:", error);
      }
    },
  },
  mounted() {
    this.getAllPolls();
  },
  created() {
    this.$root.$on('searchQueryForPollsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPolls();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPolls('pollId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
