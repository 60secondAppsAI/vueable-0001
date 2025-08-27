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
            <picture-table
            v-if="pictures && pictures.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:pictures="pictures"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-pictures="getAllPictures"
             >

            </picture-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PictureTable from "@/components/PictureTable";
import PictureService from "../services/PictureService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PictureTable,
  },
  data() {
    return {
      pictures: [],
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
    async getAllPictures(sortBy='pictureId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PictureService.getAllPictures(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.pictures.length) {
					this.pictures = response.data.pictures;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching pictures:", error);
        }
        
      } catch (error) {
        console.error("Error fetching picture details:", error);
      }
    },
  },
  mounted() {
    this.getAllPictures();
  },
  created() {
    this.$root.$on('searchQueryForPicturesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPictures();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPictures('pictureId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
