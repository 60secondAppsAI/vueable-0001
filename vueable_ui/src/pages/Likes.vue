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
            <like-table
            v-if="likes && likes.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:likes="likes"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-likes="getAllLikes"
             >

            </like-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import LikeTable from "@/components/LikeTable";
import LikeService from "../services/LikeService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    LikeTable,
  },
  data() {
    return {
      likes: [],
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
    async getAllLikes(sortBy='likeId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await LikeService.getAllLikes(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.likes.length) {
					this.likes = response.data.likes;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching likes:", error);
        }
        
      } catch (error) {
        console.error("Error fetching like details:", error);
      }
    },
  },
  mounted() {
    this.getAllLikes();
  },
  created() {
    this.$root.$on('searchQueryForLikesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllLikes();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllLikes('likeId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
