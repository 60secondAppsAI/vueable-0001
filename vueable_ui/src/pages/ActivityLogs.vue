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
            <activityLog-table
            v-if="activityLogs && activityLogs.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:activityLogs="activityLogs"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-activity-logs="getAllActivityLogs"
             >

            </activityLog-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ActivityLogTable from "@/components/ActivityLogTable";
import ActivityLogService from "../services/ActivityLogService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ActivityLogTable,
  },
  data() {
    return {
      activityLogs: [],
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
    async getAllActivityLogs(sortBy='activityLogId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ActivityLogService.getAllActivityLogs(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.activityLogs.length) {
					this.activityLogs = response.data.activityLogs;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching activityLogs:", error);
        }
        
      } catch (error) {
        console.error("Error fetching activityLog details:", error);
      }
    },
  },
  mounted() {
    this.getAllActivityLogs();
  },
  created() {
    this.$root.$on('searchQueryForActivityLogsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllActivityLogs();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllActivityLogs('activityLogId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
