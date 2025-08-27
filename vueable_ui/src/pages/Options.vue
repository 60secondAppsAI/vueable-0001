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
            <option-table
            v-if="options && options.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:options="options"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-options="getAllOptions"
             >

            </option-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import OptionTable from "@/components/OptionTable";
import OptionService from "../services/OptionService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    OptionTable,
  },
  data() {
    return {
      options: [],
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
    async getAllOptions(sortBy='optionId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await OptionService.getAllOptions(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.options.length) {
					this.options = response.data.options;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching options:", error);
        }
        
      } catch (error) {
        console.error("Error fetching option details:", error);
      }
    },
  },
  mounted() {
    this.getAllOptions();
  },
  created() {
    this.$root.$on('searchQueryForOptionsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllOptions();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllOptions('optionId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
