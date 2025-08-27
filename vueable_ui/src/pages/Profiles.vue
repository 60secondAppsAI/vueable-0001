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
            <profile-table
            v-if="profiles && profiles.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:profiles="profiles"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-profiles="getAllProfiles"
             >

            </profile-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ProfileTable from "@/components/ProfileTable";
import ProfileService from "../services/ProfileService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ProfileTable,
  },
  data() {
    return {
      profiles: [],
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
    async getAllProfiles(sortBy='profileId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ProfileService.getAllProfiles(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.profiles.length) {
					this.profiles = response.data.profiles;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching profiles:", error);
        }
        
      } catch (error) {
        console.error("Error fetching profile details:", error);
      }
    },
  },
  mounted() {
    this.getAllProfiles();
  },
  created() {
    this.$root.$on('searchQueryForProfilesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllProfiles();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllProfiles('profileId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
