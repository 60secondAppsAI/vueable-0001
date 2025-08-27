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
            <video-table
            v-if="videos && videos.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:videos="videos"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-videos="getAllVideos"
             >

            </video-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import VideoTable from "@/components/VideoTable";
import VideoService from "../services/VideoService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    VideoTable,
  },
  data() {
    return {
      videos: [],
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
    async getAllVideos(sortBy='videoId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await VideoService.getAllVideos(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.videos.length) {
					this.videos = response.data.videos;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching videos:", error);
        }
        
      } catch (error) {
        console.error("Error fetching video details:", error);
      }
    },
  },
  mounted() {
    this.getAllVideos();
  },
  created() {
    this.$root.$on('searchQueryForVideosChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllVideos();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllVideos('videoId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
